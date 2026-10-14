package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.text.Text;

/** A tiered submission budget as the submission team keeps it. */
public final class TieredSubmissionBudget {
    private String code;
    private String name;
    private String segment;
    private final boolean active;
    private String contactEmail;
    private final int durationMinutes;
    private final double amount;
    private final String ownerId;
    private final double discount;
    private TieredSubmissionBudgetStatus status;

    public TieredSubmissionBudget(
            String code,
            String name,
            String segment,
            boolean active,
            String contactEmail,
            int durationMinutes,
            double amount,
            String ownerId,
            double discount,
            TieredSubmissionBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.active = active;
        this.contactEmail = contactEmail;
        this.durationMinutes = durationMinutes;
        this.amount = amount;
        this.ownerId = ownerId;
        this.discount = discount;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public boolean isActive() {
        return active;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getAmount() {
        return amount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getDiscount() {
        return discount;
    }

    public TieredSubmissionBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(TieredSubmissionBudgetStatus status) {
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

    public boolean canMoveTo(TieredSubmissionBudgetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == TieredSubmissionBudgetStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TieredSubmissionBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered submission budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedVolume() {
        return Math.round(((double) durationMinutes + discount) * 100.0) / 100.0;
    }

    public TieredSubmissionBudget copy() {
        return new TieredSubmissionBudget(
                code,
                name,
                segment,
                active,
                contactEmail,
                durationMinutes,
                amount,
                ownerId,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
