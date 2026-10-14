package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One tiered lease score, with what the planners need to act on it. */
public final class TieredLeaseScore {
    private final String code;
    private final String title;
    private final String label;
    private final double ceiling;
    private final String summary;
    private final boolean archived;
    private final double rate;
    private final List<String> tags;
    private int version;
    private final double fxRate;
    private TieredLeaseScoreStatus status;

    public TieredLeaseScore(
            String code,
            String title,
            String label,
            double ceiling,
            String summary,
            boolean archived,
            double rate,
            List<String> tags,
            int version,
            double fxRate,
            TieredLeaseScoreStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.ceiling = ceiling;
        this.summary = summary;
        this.archived = archived;
        this.rate = rate;
        this.tags = tags;
        this.version = version;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLabel() {
        return label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getRate() {
        return rate;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getFxRate() {
        return fxRate;
    }

    public TieredLeaseScoreStatus getStatus() {
        return status;
    }

    public void setStatus(TieredLeaseScoreStatus status) {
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

    public boolean canMoveTo(TieredLeaseScoreStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TieredLeaseScoreStatus.COMPLETED || next == TieredLeaseScoreStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == TieredLeaseScoreStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == TieredLeaseScoreStatus.COMPLETED || next == TieredLeaseScoreStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == TieredLeaseScoreStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(TieredLeaseScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered lease score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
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

    public double netVolume() {
        return Math.round(ceiling * (double) version * 100.0) / 100.0;
    }

    public TieredLeaseScore copy() {
        return new TieredLeaseScore(
                code,
                title,
                label,
                ceiling,
                summary,
                archived,
                rate,
                tags,
                version,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
