package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.text.Text;

/** A allocation template as the allocation team keeps it. */
public final class AllocationTemplate {
    private String code;
    private String title;
    private String segment;
    private String entityCode;
    private final String costCenter;
    private int quantity;
    private AllocationTemplateStatus status;

    public AllocationTemplate(
            String code,
            String title,
            String segment,
            String entityCode,
            String costCenter,
            int quantity,
            AllocationTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.entityCode = entityCode;
        this.costCenter = costCenter;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public AllocationTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationTemplateStatus status) {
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

    public boolean canMoveTo(AllocationTemplateStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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
                return next == AllocationTemplateStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AllocationTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public AllocationTemplate copy() {
        return new AllocationTemplate(code, title, segment, entityCode, costCenter, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
