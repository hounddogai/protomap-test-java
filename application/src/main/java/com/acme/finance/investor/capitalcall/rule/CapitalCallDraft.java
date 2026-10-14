package com.acme.finance.investor.capitalcall.rule;

import com.acme.finance.kit.text.Text;

/** One capital call draft, with what the planners need to act on it. */
public final class CapitalCallDraft {
    private String code;
    private final String name;
    private final double threshold;
    private final String contactEmail;
    private int createdAt;
    private final double score;
    private final String segment;
    private CapitalCallDraftStatus status;

    public CapitalCallDraft(
            String code,
            String name,
            double threshold,
            String contactEmail,
            int createdAt,
            double score,
            String segment,
            CapitalCallDraftStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.contactEmail = contactEmail;
        this.createdAt = createdAt;
        this.score = score;
        this.segment = segment;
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

    public double getThreshold() {
        return threshold;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getScore() {
        return score;
    }

    public String getSegment() {
        return segment;
    }

    public CapitalCallDraftStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallDraftStatus status) {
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

    public boolean canMoveTo(CapitalCallDraftStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CapitalCallDraftStatus.REOPENED || next == CapitalCallDraftStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CapitalCallDraftStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netExposure() {
        return Math.round(score * threshold * 100.0) / 100.0;
    }

    public CapitalCallDraft copy() {
        return new CapitalCallDraft(code, name, threshold, contactEmail, createdAt, score, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
