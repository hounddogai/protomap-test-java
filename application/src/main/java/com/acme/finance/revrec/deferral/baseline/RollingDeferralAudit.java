package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a rolling deferral audit and its current status. */
public final class RollingDeferralAudit {
    private final String code;
    private final String title;
    private final double budget;
    private final String channel;
    private int version;
    private final String notes;
    private final double score;
    private int startsAt;
    private final int expiresAt;
    private final double approvalLimit;
    private final double exposure;
    private RollingDeferralAuditStatus status;

    public RollingDeferralAudit(
            String code,
            String title,
            double budget,
            String channel,
            int version,
            String notes,
            double score,
            int startsAt,
            int expiresAt,
            double approvalLimit,
            double exposure,
            RollingDeferralAuditStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.channel = channel;
        this.version = version;
        this.notes = notes;
        this.score = score;
        this.startsAt = startsAt;
        this.expiresAt = expiresAt;
        this.approvalLimit = approvalLimit;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public String getChannel() {
        return channel;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getNotes() {
        return notes;
    }

    public double getScore() {
        return score;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getExposure() {
        return exposure;
    }

    public RollingDeferralAuditStatus getStatus() {
        return status;
    }

    public void setStatus(RollingDeferralAuditStatus status) {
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

    public boolean canMoveTo(RollingDeferralAuditStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingDeferralAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling deferral audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "rolling deferral audit", code);
    }

    public double adjustedLoad() {
        return Math.round(score * budget * 100.0) / 100.0;
    }

    public RollingDeferralAudit copy() {
        return new RollingDeferralAudit(
                code,
                title,
                budget,
                channel,
                version,
                notes,
                score,
                startsAt,
                expiresAt,
                approvalLimit,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
