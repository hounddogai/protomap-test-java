package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.text.Text;

/** One submission cycle, with what the planners need to act on it. */
public final class SubmissionCycle {
    private final String code;
    private final String title;
    private final double ratio;
    private final double score;
    private final int retries;
    private final String glAccount;
    private final boolean pinned;
    private final double fxRate;
    private int endsAt;
    private final int tenorDays;
    private final int createdAt;
    private SubmissionCycleStatus status;

    public SubmissionCycle(
            String code,
            String title,
            double ratio,
            double score,
            int retries,
            String glAccount,
            boolean pinned,
            double fxRate,
            int endsAt,
            int tenorDays,
            int createdAt,
            SubmissionCycleStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.score = score;
        this.retries = retries;
        this.glAccount = glAccount;
        this.pinned = pinned;
        this.fxRate = fxRate;
        this.endsAt = endsAt;
        this.tenorDays = tenorDays;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRatio() {
        return ratio;
    }

    public double getScore() {
        return score;
    }

    public int getRetries() {
        return retries;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public SubmissionCycleStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionCycleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == SubmissionCycleStatus.IN_PROGRESS || next == SubmissionCycleStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == SubmissionCycleStatus.COMPLETED || next == SubmissionCycleStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == SubmissionCycleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "submission cycle", code);
    }

    public double effectiveExposure() {
        return Math.round(((double) tenorDays - (double) retries) * 100.0) / 100.0;
    }

    public SubmissionCycle copy() {
        return new SubmissionCycle(
                code,
                title,
                ratio,
                score,
                retries,
                glAccount,
                pinned,
                fxRate,
                endsAt,
                tenorDays,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
