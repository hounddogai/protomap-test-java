package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.text.Text;

/** A statutory return metric as the statutory return team keeps it. */
public final class StatutoryReturnMetric {
    private String code;
    private final String title;
    private final String segment;
    private final int quantity;
    private final boolean archived;
    private StatutoryReturnMetricStatus status;

    public StatutoryReturnMetric(
            String code,
            String title,
            String segment,
            int quantity,
            boolean archived,
            StatutoryReturnMetricStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.quantity = quantity;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getSegment() {
        return segment;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isArchived() {
        return archived;
    }

    public StatutoryReturnMetricStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnMetricStatus status) {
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

    public boolean canMoveTo(StatutoryReturnMetricStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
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

    public void moveTo(StatutoryReturnMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "statutory return metric", code);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public StatutoryReturnMetric copy() {
        return new StatutoryReturnMetric(code, title, segment, quantity, archived, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
