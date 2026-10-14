package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.kit.text.Text;

/** A allocation preference. Its code is unique within a tenant. */
public final class AllocationPreference {
    private String code;
    private final String title;
    private final double weight;
    private String category;
    private final String contactEmail;
    private AllocationPreferenceStatus status;

    public AllocationPreference(
            String code,
            String title,
            double weight,
            String category,
            String contactEmail,
            AllocationPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.category = category;
        this.contactEmail = contactEmail;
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

    public double getWeight() {
        return weight;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public AllocationPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationPreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == AllocationPreferenceStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == AllocationPreferenceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AllocationPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "allocation preference", code);
    }

    public double measuredValue() {
        return weight;
    }

    public AllocationPreference copy() {
        return new AllocationPreference(code, title, weight, category, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
