package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a spend limit window and its current status. */
public final class SpendLimitWindow {
    private final String code;
    private final String label;
    private final String source;
    private final boolean archived;
    private final int valueDate;
    private final boolean active;
    private final double rate;
    private final List<String> tags;
    private final String segment;
    private final String channel;
    private SpendLimitWindowStatus status;

    public SpendLimitWindow(
            String code,
            String label,
            String source,
            boolean archived,
            int valueDate,
            boolean active,
            double rate,
            List<String> tags,
            String segment,
            String channel,
            SpendLimitWindowStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.archived = archived;
        this.valueDate = valueDate;
        this.active = active;
        this.rate = rate;
        this.tags = tags;
        this.segment = segment;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isActive() {
        return active;
    }

    public double getRate() {
        return rate;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getSegment() {
        return segment;
    }

    public String getChannel() {
        return channel;
    }

    public SpendLimitWindowStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitWindowStatus status) {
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

    public boolean canMoveTo(SpendLimitWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == SpendLimitWindowStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netLoad() {
        return Math.round((rate + (double) valueDate) * 100.0) / 100.0;
    }

    public SpendLimitWindow copy() {
        return new SpendLimitWindow(
                code,
                label,
                source,
                archived,
                valueDate,
                active,
                rate,
                tags,
                segment,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
