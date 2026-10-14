package com.acme.finance.regreport.statutoryreturn.draft;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One statutory return score, with what the planners need to act on it. */
public final class StatutoryReturnScore {
    private final String code;
    private final String label;
    private final double score;
    private final int bookingDate;
    private int updatedAt;
    private final Map<String, String> attributes;
    private StatutoryReturnScoreStatus status;

    public StatutoryReturnScore(
            String code,
            String label,
            double score,
            int bookingDate,
            int updatedAt,
            Map<String, String> attributes,
            StatutoryReturnScoreStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.bookingDate = bookingDate;
        this.updatedAt = updatedAt;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public StatutoryReturnScoreStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StatutoryReturnScoreStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == StatutoryReturnScoreStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == StatutoryReturnScoreStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "statutory return score", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedLoad() {
        return Math.round(((double) bookingDate - (double) updatedAt) * 100.0) / 100.0;
    }

    public StatutoryReturnScore copy() {
        return new StatutoryReturnScore(code, label, score, bookingDate, updatedAt, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
