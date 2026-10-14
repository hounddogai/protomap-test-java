package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.text.Text;

/** The record of a batched journal draft and its current status. */
public final class BatchedJournalDraft {
    private String code;
    private final String name;
    private final int valueDate;
    private int endsAt;
    private final double cost;
    private final double minimum;
    private final int expiresAt;
    private final double score;
    private String locale;
    private final double interestRate;
    private BatchedJournalDraftStatus status;

    public BatchedJournalDraft(
            String code,
            String name,
            int valueDate,
            int endsAt,
            double cost,
            double minimum,
            int expiresAt,
            double score,
            String locale,
            double interestRate,
            BatchedJournalDraftStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.endsAt = endsAt;
        this.cost = cost;
        this.minimum = minimum;
        this.expiresAt = expiresAt;
        this.score = score;
        this.locale = locale;
        this.interestRate = interestRate;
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

    public int getValueDate() {
        return valueDate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getCost() {
        return cost;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public double getScore() {
        return score;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public BatchedJournalDraftStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedJournalDraftStatus status) {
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

    public boolean canMoveTo(BatchedJournalDraftStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BatchedJournalDraftStatus.PUBLISHED || next == BatchedJournalDraftStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(BatchedJournalDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched journal draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "batched journal draft", code);
    }

    public double netExposure() {
        return Math.round((interestRate - cost) * 100.0) / 100.0;
    }

    public BatchedJournalDraft copy() {
        return new BatchedJournalDraft(
                code,
                name,
                valueDate,
                endsAt,
                cost,
                minimum,
                expiresAt,
                score,
                locale,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
