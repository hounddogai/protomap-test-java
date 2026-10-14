package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One schedule digest, with what the planners need to act on it. */
public final class ScheduleDigest {
    private final String code;
    private String label;
    private String region;
    private final List<String> tags;
    private final String counterparty;
    private final String currency;
    private int revision;
    private double rate;
    private final String summary;
    private ScheduleDigestStatus status;

    public ScheduleDigest(
            String code,
            String label,
            String region,
            List<String> tags,
            String counterparty,
            String currency,
            int revision,
            double rate,
            String summary,
            ScheduleDigestStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.tags = tags;
        this.counterparty = counterparty;
        this.currency = currency;
        this.revision = revision;
        this.rate = rate;
        this.summary = summary;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCurrency() {
        return currency;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getSummary() {
        return summary;
    }

    public ScheduleDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleDigestStatus status) {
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

    public boolean canMoveTo(ScheduleDigestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ScheduleDigestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ScheduleDigestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ScheduleDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "schedule digest", code);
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
        return Math.round(rate * (double) revision * 100.0) / 100.0;
    }

    public ScheduleDigest copy() {
        return new ScheduleDigest(code, label, region, tags, counterparty, currency, revision, rate, summary, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
