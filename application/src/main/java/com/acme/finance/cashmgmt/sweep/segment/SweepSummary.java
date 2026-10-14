package com.acme.finance.cashmgmt.sweep.segment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a sweep summary and its current status. */
public final class SweepSummary {
    private final String code;
    private final String name;
    private final boolean archived;
    private final int windowDays;
    private int endsAt;
    private final String summary;
    private final String currency;
    private final int capacity;
    private final List<String> tags;
    private final int valueDate;
    private SweepSummaryStatus status;

    public SweepSummary(
            String code,
            String name,
            boolean archived,
            int windowDays,
            int endsAt,
            String summary,
            String currency,
            int capacity,
            List<String> tags,
            int valueDate,
            SweepSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.windowDays = windowDays;
        this.endsAt = endsAt;
        this.summary = summary;
        this.currency = currency;
        this.capacity = capacity;
        this.tags = tags;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getSummary() {
        return summary;
    }

    public String getCurrency() {
        return currency;
    }

    public int getCapacity() {
        return capacity;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getValueDate() {
        return valueDate;
    }

    public SweepSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(SweepSummaryStatus status) {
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

    public boolean canMoveTo(SweepSummaryStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == SweepSummaryStatus.REJECTED || next == SweepSummaryStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == SweepSummaryStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SweepSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "sweep summary", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveTotal() {
        return Math.round((double) windowDays * (double) capacity * 100.0) / 100.0;
    }

    public SweepSummary copy() {
        return new SweepSummary(
                code,
                name,
                archived,
                windowDays,
                endsAt,
                summary,
                currency,
                capacity,
                tags,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
