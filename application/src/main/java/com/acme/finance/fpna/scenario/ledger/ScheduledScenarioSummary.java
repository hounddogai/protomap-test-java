package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A scheduled scenario summary. Its code is unique within a tenant. */
public final class ScheduledScenarioSummary {
    private final String code;
    private String title;
    private final int windowDays;
    private double score;
    private final int batchSize;
    private final boolean archived;
    private double minimum;
    private String category;
    private final int sequence;
    private final Map<String, String> attributes;
    private ScheduledScenarioSummaryStatus status;

    public ScheduledScenarioSummary(
            String code,
            String title,
            int windowDays,
            double score,
            int batchSize,
            boolean archived,
            double minimum,
            String category,
            int sequence,
            Map<String, String> attributes,
            ScheduledScenarioSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.windowDays = windowDays;
        this.score = score;
        this.batchSize = batchSize;
        this.archived = archived;
        this.minimum = minimum;
        this.category = category;
        this.sequence = sequence;
        this.attributes = attributes;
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

    public int getWindowDays() {
        return windowDays;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getSequence() {
        return sequence;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public ScheduledScenarioSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledScenarioSummaryStatus status) {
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

    public boolean canMoveTo(ScheduledScenarioSummaryStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduledScenarioSummaryStatus.SCHEDULED || next == ScheduledScenarioSummaryStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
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
                return next == ScheduledScenarioSummaryStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledScenarioSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled scenario summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled scenario summary", code);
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

    public double effectiveLoad() {
        return Math.round((score + (double) windowDays) * 100.0) / 100.0;
    }

    public ScheduledScenarioSummary copy() {
        return new ScheduledScenarioSummary(
                code,
                title,
                windowDays,
                score,
                batchSize,
                archived,
                minimum,
                category,
                sequence,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
