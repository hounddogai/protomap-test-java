package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One global liquidity ledger, with what the planners need to act on it. */
public final class GlobalLiquidityLedger {
    private final String code;
    private final String label;
    private final double principal;
    private final String counterparty;
    private final Map<String, String> attributes;
    private GlobalLiquidityLedgerStatus status;

    public GlobalLiquidityLedger(
            String code,
            String label,
            double principal,
            String counterparty,
            Map<String, String> attributes,
            GlobalLiquidityLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.counterparty = counterparty;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public GlobalLiquidityLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalLiquidityLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalLiquidityLedgerStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == GlobalLiquidityLedgerStatus.COMPLETED || next == GlobalLiquidityLedgerStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == GlobalLiquidityLedgerStatus.COMPLETED || next == GlobalLiquidityLedgerStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalLiquidityLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global liquidity ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return principal;
    }

    public GlobalLiquidityLedger copy() {
        return new GlobalLiquidityLedger(code, label, principal, counterparty, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
