package com.bankingcore.account.web.dtos;

/**
 * Shared validation ceiling for any single deposit/withdraw/transfer amount
 * request. An arbitrary but deliberate limit - without one, a valid session
 * could submit an unbounded BigDecimal in a single request; this doesn't
 * claim to be a real business limit (there's no requirement doc backing this
 * exact number), just a sane guardrail. Package-private: only the DTOs in
 * this package need it.
 */
final class AmountLimits {

    static final String MAX = "1000000";

    private AmountLimits() {
    }
}
