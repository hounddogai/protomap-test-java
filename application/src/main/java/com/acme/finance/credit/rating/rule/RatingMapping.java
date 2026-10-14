package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.text.Text;

/** A rating mapping. Its code is unique within a tenant. */
public final class RatingMapping {
    private final String code;
    private String title;
    private String summary;
    private String segment;
    private final String currency;
    private final String source;
    private final String category;
    private final boolean approved;
    private final int priority;
    private final String unit;
    private int expiresAt;
    private RatingMappingStatus status;

    public RatingMapping(
            String code,
            String title,
            String summary,
            String segment,
            String currency,
            String source,
            String category,
            boolean approved,
            int priority,
            String unit,
            int expiresAt,
            RatingMappingStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.segment = segment;
        this.currency = currency;
        this.source = source;
        this.category = category;
        this.approved = approved;
        this.priority = priority;
        this.unit = unit;
        this.expiresAt = expiresAt;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getCurrency() {
        return currency;
    }

    public String getSource() {
        return source;
    }

    public String getCategory() {
        return category;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getPriority() {
        return priority;
    }

    public String getUnit() {
        return unit;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public RatingMappingStatus getStatus() {
        return status;
    }

    public void setStatus(RatingMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingMappingStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == RatingMappingStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == RatingMappingStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RatingMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedLoad() {
        return Math.round(((double) priority - (double) expiresAt) * 100.0) / 100.0;
    }

    public RatingMapping copy() {
        return new RatingMapping(
                code,
                title,
                summary,
                segment,
                currency,
                source,
                category,
                approved,
                priority,
                unit,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
