package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.text.Text;

/** One consolidation summary, with what the planners need to act on it. */
public final class ConsolidationSummary {
    private final String code;
    private String label;
    private double margin;
    private final String source;
    private final int limit;
    private final boolean archived;
    private int createdAt;
    private final String entityCode;
    private final double taxRate;
    private final int windowDays;
    private final int capacity;
    private ConsolidationSummaryStatus status;

    public ConsolidationSummary(
            String code,
            String label,
            double margin,
            String source,
            int limit,
            boolean archived,
            int createdAt,
            String entityCode,
            double taxRate,
            int windowDays,
            int capacity,
            ConsolidationSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.source = source;
        this.limit = limit;
        this.archived = archived;
        this.createdAt = createdAt;
        this.entityCode = entityCode;
        this.taxRate = taxRate;
        this.windowDays = windowDays;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getSource() {
        return source;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getCapacity() {
        return capacity;
    }

    public ConsolidationSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationSummaryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ConsolidationSummaryStatus.GRANTED || next == ConsolidationSummaryStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ConsolidationSummaryStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "consolidation summary", code);
    }

    public double effectiveExposure() {
        return Math.round((taxRate + (double) windowDays) * 100.0) / 100.0;
    }

    public ConsolidationSummary copy() {
        return new ConsolidationSummary(
                code,
                label,
                margin,
                source,
                limit,
                archived,
                createdAt,
                entityCode,
                taxRate,
                windowDays,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
