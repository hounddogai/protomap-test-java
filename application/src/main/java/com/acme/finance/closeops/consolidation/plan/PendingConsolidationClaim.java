package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a pending consolidation claim and its current status. */
public final class PendingConsolidationClaim {
    private final String code;
    private final String name;
    private final double taxRate;
    private final String notes;
    private final String invoiceRef;
    private final List<String> tags;
    private final double discount;
    private PendingConsolidationClaimStatus status;

    public PendingConsolidationClaim(
            String code,
            String name,
            double taxRate,
            String notes,
            String invoiceRef,
            List<String> tags,
            double discount,
            PendingConsolidationClaimStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.notes = notes;
        this.invoiceRef = invoiceRef;
        this.tags = tags;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getNotes() {
        return notes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getDiscount() {
        return discount;
    }

    public PendingConsolidationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(PendingConsolidationClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingConsolidationClaimStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == PendingConsolidationClaimStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingConsolidationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending consolidation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round((taxRate - discount) * 100.0) / 100.0;
    }

    public PendingConsolidationClaim copy() {
        return new PendingConsolidationClaim(code, name, taxRate, notes, invoiceRef, tags, discount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
