package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.text.Text;

/** One accrual policy, with what the planners need to act on it. */
public final class AccrualPolicy {
    private String code;
    private final String title;
    private final String description;
    private final String label;
    private final boolean pinned;
    private final String contactEmail;
    private final double score;
    private AccrualPolicyStatus status;

    public AccrualPolicy(
            String code,
            String title,
            String description,
            String label,
            boolean pinned,
            String contactEmail,
            double score,
            AccrualPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.label = label;
        this.pinned = pinned;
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

    public String getDescription() {
        return description;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getScore() {
        return score;
    }

    public AccrualPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualPolicyStatus status) {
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

    public boolean canMoveTo(AccrualPolicyStatus next) {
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
                return next == AccrualPolicyStatus.PUBLISHED || next == AccrualPolicyStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == AccrualPolicyStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AccrualPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return score;
    }

    public AccrualPolicy copy() {
        return new AccrualPolicy(code, title, description, label, pinned, contactEmail, score, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
