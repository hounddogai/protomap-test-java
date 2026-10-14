package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a capped deferral checkpoint and its current status. */
public final class CappedDeferralCheckpoint {
    private final String code;
    private final String title;
    private final int graceDays;
    private final String region;
    private final String channel;
    private final int windowDays;
    private final double minimum;
    private final double budget;
    private final String source;
    private final List<String> tags;
    private CappedDeferralCheckpointStatus status;

    public CappedDeferralCheckpoint(
            String code,
            String title,
            int graceDays,
            String region,
            String channel,
            int windowDays,
            double minimum,
            double budget,
            String source,
            List<String> tags,
            CappedDeferralCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.region = region;
        this.channel = channel;
        this.windowDays = windowDays;
        this.minimum = minimum;
        this.budget = budget;
        this.source = source;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getRegion() {
        return region;
    }

    public String getChannel() {
        return channel;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getBudget() {
        return budget;
    }

    public String getSource() {
        return source;
    }

    public List<String> getTags() {
        return tags;
    }

    public CappedDeferralCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(CappedDeferralCheckpointStatus status) {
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

    public boolean canMoveTo(CappedDeferralCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedDeferralCheckpointStatus.REOPENED || next == CappedDeferralCheckpointStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == CappedDeferralCheckpointStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == CappedDeferralCheckpointStatus.REOPENED || next == CappedDeferralCheckpointStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedDeferralCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped deferral checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped deferral checkpoint", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedTotal() {
        return Math.round((minimum - (double) windowDays) * 100.0) / 100.0;
    }

    public CappedDeferralCheckpoint copy() {
        return new CappedDeferralCheckpoint(
                code,
                title,
                graceDays,
                region,
                channel,
                windowDays,
                minimum,
                budget,
                source,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
