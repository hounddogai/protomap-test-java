package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.text.Text;

/** The record of a submission tier and its current status. */
public final class SubmissionTier {
    private final String code;
    private String title;
    private double score;
    private String region;
    private final String label;
    private final boolean pinned;
    private SubmissionTierStatus status;

    public SubmissionTier(
            String code,
            String title,
            double score,
            String region,
            String label,
            boolean pinned,
            SubmissionTierStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.region = region;
        this.label = label;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public SubmissionTierStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionTierStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SubmissionTierStatus.RESOLVED || next == SubmissionTierStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == SubmissionTierStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == SubmissionTierStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == SubmissionTierStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "submission tier", code);
    }

    public double measuredValue() {
        return score;
    }

    public SubmissionTier copy() {
        return new SubmissionTier(code, title, score, region, label, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
