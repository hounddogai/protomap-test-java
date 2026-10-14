package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a fallback capital call score and its current status. */
public final class FallbackCapitalCallScore {
    private String code;
    private String label;
    private String summary;
    private final boolean approved;
    private final boolean visible;
    private final double score;
    private FallbackCapitalCallScoreStatus status;

    public FallbackCapitalCallScore(
            String code,
            String label,
            String summary,
            boolean approved,
            boolean visible,
            double score,
            FallbackCapitalCallScoreStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.approved = approved;
        this.visible = visible;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getScore() {
        return score;
    }

    public FallbackCapitalCallScoreStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackCapitalCallScoreStatus status) {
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

    public boolean canMoveTo(FallbackCapitalCallScoreStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == FallbackCapitalCallScoreStatus.COMPLETED || next == FallbackCapitalCallScoreStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackCapitalCallScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback capital call score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback capital call score", code);
    }

    public double measuredValue() {
        return score;
    }

    public FallbackCapitalCallScore copy() {
        return new FallbackCapitalCallScore(code, label, summary, approved, visible, score, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
