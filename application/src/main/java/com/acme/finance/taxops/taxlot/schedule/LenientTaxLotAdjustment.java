package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.text.Text;

/** A lenient tax lot adjustment as the tax lot team keeps it. */
public final class LenientTaxLotAdjustment {
    private final String code;
    private final String label;
    private final boolean active;
    private final String ledgerCode;
    private final double principal;
    private final double discount;
    private LenientTaxLotAdjustmentStatus status;

    public LenientTaxLotAdjustment(
            String code,
            String label,
            boolean active,
            String ledgerCode,
            double principal,
            double discount,
            LenientTaxLotAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.ledgerCode = ledgerCode;
        this.principal = principal;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getDiscount() {
        return discount;
    }

    public LenientTaxLotAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(LenientTaxLotAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientTaxLotAdjustmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientTaxLotAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient tax lot adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveTotal() {
        return Math.round((discount + principal) * 100.0) / 100.0;
    }

    public LenientTaxLotAdjustment copy() {
        return new LenientTaxLotAdjustment(code, label, active, ledgerCode, principal, discount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
