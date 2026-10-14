package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.text.Text;

/** One collateral bundle, with what the planners need to act on it. */
public final class CollateralBundle {
    private final String code;
    private final String label;
    private final double principal;
    private final String notes;
    private final String ledgerCode;
    private CollateralBundleStatus status;

    public CollateralBundle(
            String code,
            String label,
            double principal,
            String notes,
            String ledgerCode,
            CollateralBundleStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.notes = notes;
        this.ledgerCode = ledgerCode;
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

    public String getNotes() {
        return notes;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public CollateralBundleStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralBundleStatus status) {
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

    public boolean canMoveTo(CollateralBundleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CollateralBundleStatus.REJECTED;
            }
            case APPROVED -> {
                return next == CollateralBundleStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == CollateralBundleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CollateralBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return principal;
    }

    public CollateralBundle copy() {
        return new CollateralBundle(code, label, principal, notes, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
