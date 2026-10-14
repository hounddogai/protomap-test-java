package com.acme.finance.spendctl.receipt.receiptquota;

import com.acme.finance.kit.text.Text;

/** A receipt request as the receipt team keeps it. */
public final class ReceiptRequest {
    private final String code;
    private final String title;
    private final double threshold;
    private final String source;
    private final int attempts;
    private int startsAt;
    private final double score;
    private final String name;
    private ReceiptRequestStatus status;

    public ReceiptRequest(
            String code,
            String title,
            double threshold,
            String source,
            int attempts,
            int startsAt,
            double score,
            String name,
            ReceiptRequestStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.source = source;
        this.attempts = attempts;
        this.startsAt = startsAt;
        this.score = score;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getSource() {
        return source;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getScore() {
        return score;
    }

    public String getName() {
        return name;
    }

    public ReceiptRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptRequestStatus status) {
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

    public boolean canMoveTo(ReceiptRequestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ReceiptRequestStatus.IN_REVIEW || next == ReceiptRequestStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ReceiptRequestStatus.REOPENED || next == ReceiptRequestStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReceiptRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveTotal() {
        return Math.round((double) attempts * (double) startsAt * 100.0) / 100.0;
    }

    public ReceiptRequest copy() {
        return new ReceiptRequest(code, title, threshold, source, attempts, startsAt, score, name, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
