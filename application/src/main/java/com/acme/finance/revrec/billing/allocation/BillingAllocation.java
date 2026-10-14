package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.text.Text;

/** A billing allocation as the billing team keeps it. */
public final class BillingAllocation {
    private String code;
    private final String title;
    private String country;
    private String entityCode;
    private final String ownerId;
    private final String contactEmail;
    private double score;
    private BillingAllocationStatus status;

    public BillingAllocation(
            String code,
            String title,
            String country,
            String entityCode,
            String ownerId,
            String contactEmail,
            double score,
            BillingAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.entityCode = entityCode;
        this.ownerId = ownerId;
        this.contactEmail = contactEmail;
        this.score = score;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public BillingAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(BillingAllocationStatus status) {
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

    public boolean canMoveTo(BillingAllocationStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == BillingAllocationStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BillingAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return score;
    }

    public BillingAllocation copy() {
        return new BillingAllocation(code, title, country, entityCode, ownerId, contactEmail, score, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
