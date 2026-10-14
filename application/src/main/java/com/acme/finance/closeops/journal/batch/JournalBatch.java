package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.text.Text;

/** The record of a journal batch and its current status. */
public final class JournalBatch {
    private final String code;
    private final String title;
    private final int batchSize;
    private int updatedAt;
    private final String notes;
    private final double score;
    private JournalBatchStatus status;

    public JournalBatch(
            String code,
            String title,
            int batchSize,
            int updatedAt,
            String notes,
            double score,
            JournalBatchStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.updatedAt = updatedAt;
        this.notes = notes;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getNotes() {
        return notes;
    }

    public double getScore() {
        return score;
    }

    public JournalBatchStatus getStatus() {
        return status;
    }

    public void setStatus(JournalBatchStatus status) {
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

    public boolean canMoveTo(JournalBatchStatus next) {
        switch (status) {
            case IDLE -> {
                return next == JournalBatchStatus.READY;
            }
            case WARMING -> {
                return next == JournalBatchStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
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

    public void moveTo(JournalBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedValue() {
        return Math.round(((double) updatedAt - (double) batchSize) * 100.0) / 100.0;
    }

    public JournalBatch copy() {
        return new JournalBatch(code, title, batchSize, updatedAt, notes, score, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
