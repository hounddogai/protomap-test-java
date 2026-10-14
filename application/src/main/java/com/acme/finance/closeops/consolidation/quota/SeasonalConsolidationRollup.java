package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a seasonal consolidation rollup and its current status. */
public final class SeasonalConsolidationRollup {
    private String code;
    private final String title;
    private final String source;
    private final List<String> tags;
    private final int valueDate;
    private double maximum;
    private double ratio;
    private final boolean visible;
    private final int sequence;
    private SeasonalConsolidationRollupStatus status;

    public SeasonalConsolidationRollup(
            String code,
            String title,
            String source,
            List<String> tags,
            int valueDate,
            double maximum,
            double ratio,
            boolean visible,
            int sequence,
            SeasonalConsolidationRollupStatus status) {
        this.code = code;
        this.title = title;
        this.source = source;
        this.tags = tags;
        this.valueDate = valueDate;
        this.maximum = maximum;
        this.ratio = ratio;
        this.visible = visible;
        this.sequence = sequence;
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

    public String getSource() {
        return source;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getSequence() {
        return sequence;
    }

    public SeasonalConsolidationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalConsolidationRollupStatus status) {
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

    public boolean canMoveTo(SeasonalConsolidationRollupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SeasonalConsolidationRollupStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == SeasonalConsolidationRollupStatus.REOPENED || next == SeasonalConsolidationRollupStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == SeasonalConsolidationRollupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalConsolidationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal consolidation rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round(((double) valueDate + (double) sequence) * 100.0) / 100.0;
    }

    public SeasonalConsolidationRollup copy() {
        return new SeasonalConsolidationRollup(
                code,
                title,
                source,
                tags,
                valueDate,
                maximum,
                ratio,
                visible,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
