package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.text.Text;

/** A commitment preference as the commitment team keeps it. */
public final class CommitmentPreference {
    private final String code;
    private final String title;
    private int revision;
    private int startsAt;
    private String summary;
    private final int durationMinutes;
    private int attempts;
    private CommitmentPreferenceStatus status;

    public CommitmentPreference(
            String code,
            String title,
            int revision,
            int startsAt,
            String summary,
            int durationMinutes,
            int attempts,
            CommitmentPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.startsAt = startsAt;
        this.summary = summary;
        this.durationMinutes = durationMinutes;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public CommitmentPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentPreferenceStatus status) {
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

    public boolean canMoveTo(CommitmentPreferenceStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CommitmentPreferenceStatus.PUBLISHED || next == CommitmentPreferenceStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == CommitmentPreferenceStatus.PUBLISHED || next == CommitmentPreferenceStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CommitmentPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "commitment preference", code);
    }

    public double weightedLoad() {
        return Math.round(((double) attempts + (double) startsAt) * 100.0) / 100.0;
    }

    public CommitmentPreference copy() {
        return new CommitmentPreference(code, title, revision, startsAt, summary, durationMinutes, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
