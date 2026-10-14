package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a lenient contract bundle and its current status. */
public final class LenientContractBundle {
    private String code;
    private String label;
    private double margin;
    private final String ledgerCode;
    private String ownerId;
    private LenientContractBundleStatus status;

    public LenientContractBundle(
            String code,
            String label,
            double margin,
            String ledgerCode,
            String ownerId,
            LenientContractBundleStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.ledgerCode = ledgerCode;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public LenientContractBundleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientContractBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientContractBundleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LenientContractBundleStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LenientContractBundleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LenientContractBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient contract bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient contract bundle", code);
    }

    public double measuredValue() {
        return margin;
    }

    public LenientContractBundle copy() {
        return new LenientContractBundle(code, label, margin, ledgerCode, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
