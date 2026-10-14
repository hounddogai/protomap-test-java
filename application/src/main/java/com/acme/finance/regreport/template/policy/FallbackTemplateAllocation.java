package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.text.Text;

/** A fallback template allocation. Its code is unique within a tenant. */
public final class FallbackTemplateAllocation {
    private String code;
    private final String name;
    private String notes;
    private int capacity;
    private final String currency;
    private final boolean pinned;
    private final String category;
    private FallbackTemplateAllocationStatus status;

    public FallbackTemplateAllocation(
            String code,
            String name,
            String notes,
            int capacity,
            String currency,
            boolean pinned,
            String category,
            FallbackTemplateAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.capacity = capacity;
        this.currency = currency;
        this.pinned = pinned;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getCurrency() {
        return currency;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getCategory() {
        return category;
    }

    public FallbackTemplateAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackTemplateAllocationStatus status) {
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

    public boolean canMoveTo(FallbackTemplateAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FallbackTemplateAllocationStatus.VALIDATED || next == FallbackTemplateAllocationStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == FallbackTemplateAllocationStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == FallbackTemplateAllocationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackTemplateAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback template allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) capacity;
    }

    public FallbackTemplateAllocation copy() {
        return new FallbackTemplateAllocation(code, name, notes, capacity, currency, pinned, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
