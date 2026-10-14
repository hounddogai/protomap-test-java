package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.kit.text.Text;

/** A strict credit line score as the credit line team keeps it. */
public final class StrictCreditLineScore {
    private String code;
    private String label;
    private final boolean pinned;
    private String invoiceRef;
    private double weight;
    private StrictCreditLineScoreStatus status;

    public StrictCreditLineScore(
            String code,
            String label,
            boolean pinned,
            String invoiceRef,
            double weight,
            StrictCreditLineScoreStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.invoiceRef = invoiceRef;
        this.weight = weight;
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

    public boolean isPinned() {
        return pinned;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public StrictCreditLineScoreStatus getStatus() {
        return status;
    }

    public void setStatus(StrictCreditLineScoreStatus status) {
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

    public boolean canMoveTo(StrictCreditLineScoreStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StrictCreditLineScoreStatus.PUBLISHED || next == StrictCreditLineScoreStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictCreditLineScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict credit line score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return weight;
    }

    public StrictCreditLineScore copy() {
        return new StrictCreditLineScore(code, label, pinned, invoiceRef, weight, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
