package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.text.Text;

/** One adaptive submission draft, with what the planners need to act on it. */
public final class AdaptiveSubmissionDraft {
    private String code;
    private String name;
    private double amount;
    private final int quantity;
    private double score;
    private int startsAt;
    private int revision;
    private final double ceiling;
    private AdaptiveSubmissionDraftStatus status;

    public AdaptiveSubmissionDraft(
            String code,
            String name,
            double amount,
            int quantity,
            double score,
            int startsAt,
            int revision,
            double ceiling,
            AdaptiveSubmissionDraftStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.quantity = quantity;
        this.score = score;
        this.startsAt = startsAt;
        this.revision = revision;
        this.ceiling = ceiling;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCeiling() {
        return ceiling;
    }

    public AdaptiveSubmissionDraftStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveSubmissionDraftStatus status) {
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

    public boolean canMoveTo(AdaptiveSubmissionDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AdaptiveSubmissionDraftStatus.SCHEDULED || next == AdaptiveSubmissionDraftStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == AdaptiveSubmissionDraftStatus.IN_PROGRESS || next == AdaptiveSubmissionDraftStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == AdaptiveSubmissionDraftStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveSubmissionDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive submission draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedValue() {
        return Math.round(((double) startsAt - score) * 100.0) / 100.0;
    }

    public AdaptiveSubmissionDraft copy() {
        return new AdaptiveSubmissionDraft(code, name, amount, quantity, score, startsAt, revision, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
