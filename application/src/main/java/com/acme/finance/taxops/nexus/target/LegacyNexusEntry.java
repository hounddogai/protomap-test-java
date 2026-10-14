package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.text.Text;

/** A legacy nexus entry as the nexus team keeps it. */
public final class LegacyNexusEntry {
    private final String code;
    private final String title;
    private final double score;
    private final String source;
    private final double maximum;
    private final String channel;
    private final double discount;
    private LegacyNexusEntryStatus status;

    public LegacyNexusEntry(
            String code,
            String title,
            double score,
            String source,
            double maximum,
            String channel,
            double discount,
            LegacyNexusEntryStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.source = source;
        this.maximum = maximum;
        this.channel = channel;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getScore() {
        return score;
    }

    public String getSource() {
        return source;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getChannel() {
        return channel;
    }

    public double getDiscount() {
        return discount;
    }

    public LegacyNexusEntryStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyNexusEntryStatus status) {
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

    public boolean canMoveTo(LegacyNexusEntryStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == LegacyNexusEntryStatus.READY;
            }
            case READY -> {
                return next == LegacyNexusEntryStatus.DRAINING;
            }
            case DRAINING -> {
                return next == LegacyNexusEntryStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LegacyNexusEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy nexus entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netLoad() {
        return Math.round((score - maximum) * 100.0) / 100.0;
    }

    public LegacyNexusEntry copy() {
        return new LegacyNexusEntry(code, title, score, source, maximum, channel, discount, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
