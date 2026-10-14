package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.text.Text;

/** One primary commitment rule, with what the planners need to act on it. */
public final class PrimaryCommitmentRule {
    private String code;
    private String title;
    private final boolean approved;
    private final boolean visible;
    private final String notes;
    private final String timezone;
    private int expiresAt;
    private int retries;
    private final String contactEmail;
    private final int durationMinutes;
    private final String ownerId;
    private PrimaryCommitmentRuleStatus status;

    public PrimaryCommitmentRule(
            String code,
            String title,
            boolean approved,
            boolean visible,
            String notes,
            String timezone,
            int expiresAt,
            int retries,
            String contactEmail,
            int durationMinutes,
            String ownerId,
            PrimaryCommitmentRuleStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.visible = visible;
        this.notes = notes;
        this.timezone = timezone;
        this.expiresAt = expiresAt;
        this.retries = retries;
        this.contactEmail = contactEmail;
        this.durationMinutes = durationMinutes;
        this.ownerId = ownerId;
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

    public boolean isApproved() {
        return approved;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getNotes() {
        return notes;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public PrimaryCommitmentRuleStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryCommitmentRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryCommitmentRuleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PrimaryCommitmentRuleStatus.READY || next == PrimaryCommitmentRuleStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryCommitmentRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary commitment rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netTotal() {
        return Math.round(((double) retries + (double) durationMinutes) * 100.0) / 100.0;
    }

    public PrimaryCommitmentRule copy() {
        return new PrimaryCommitmentRule(
                code,
                title,
                approved,
                visible,
                notes,
                timezone,
                expiresAt,
                retries,
                contactEmail,
                durationMinutes,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
