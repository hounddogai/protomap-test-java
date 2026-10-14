package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.text.Text;

/** A allocation target. Its code is unique within a tenant. */
public final class AllocationTarget {
    private String code;
    private String label;
    private final double discount;
    private final double ratio;
    private String name;
    private final String entityCode;
    private final boolean archived;
    private final String invoiceRef;
    private AllocationTargetStatus status;

    public AllocationTarget(
            String code,
            String label,
            double discount,
            double ratio,
            String name,
            String entityCode,
            boolean archived,
            String invoiceRef,
            AllocationTargetStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.ratio = ratio;
        this.name = name;
        this.entityCode = entityCode;
        this.archived = archived;
        this.invoiceRef = invoiceRef;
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

    public double getDiscount() {
        return discount;
    }

    public double getRatio() {
        return ratio;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public AllocationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationTargetStatus status) {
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

    public boolean canMoveTo(AllocationTargetStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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
                return next == AllocationTargetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AllocationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedLoad() {
        return Math.round((discount - ratio) * 100.0) / 100.0;
    }

    public AllocationTarget copy() {
        return new AllocationTarget(code, label, discount, ratio, name, entityCode, archived, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
