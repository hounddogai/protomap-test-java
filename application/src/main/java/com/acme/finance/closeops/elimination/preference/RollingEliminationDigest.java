package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A rolling elimination digest as the elimination team keeps it. */
public final class RollingEliminationDigest {
    private final String code;
    private final String title;
    private final int capacity;
    private String channel;
    private final List<String> tags;
    private int startsAt;
    private int tenorDays;
    private RollingEliminationDigestStatus status;

    public RollingEliminationDigest(
            String code,
            String title,
            int capacity,
            String channel,
            List<String> tags,
            int startsAt,
            int tenorDays,
            RollingEliminationDigestStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.channel = channel;
        this.tags = tags;
        this.startsAt = startsAt;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public RollingEliminationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(RollingEliminationDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingEliminationDigestStatus next) {
        switch (status) {
            case NEW -> {
                return next == RollingEliminationDigestStatus.QUEUED || next == RollingEliminationDigestStatus.DONE;
            }
            case QUEUED -> {
                return next == RollingEliminationDigestStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingEliminationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling elimination digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netValue() {
        return Math.round(((double) startsAt - (double) capacity) * 100.0) / 100.0;
    }

    public RollingEliminationDigest copy() {
        return new RollingEliminationDigest(code, title, capacity, channel, tags, startsAt, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
