package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A weighted credit line assignment as the credit line team keeps it. */
public final class WeightedCreditLineAssignment {
    private String code;
    private final String title;
    private final String region;
    private final double exposure;
    private final boolean pinned;
    private final String segment;
    private final String summary;
    private final List<String> tags;
    private final String timezone;
    private double rate;
    private int sequence;
    private WeightedCreditLineAssignmentStatus status;

    public WeightedCreditLineAssignment(
            String code,
            String title,
            String region,
            double exposure,
            boolean pinned,
            String segment,
            String summary,
            List<String> tags,
            String timezone,
            double rate,
            int sequence,
            WeightedCreditLineAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.exposure = exposure;
        this.pinned = pinned;
        this.segment = segment;
        this.summary = summary;
        this.tags = tags;
        this.timezone = timezone;
        this.rate = rate;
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

    public String getRegion() {
        return region;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSegment() {
        return segment;
    }

    public String getSummary() {
        return summary;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public WeightedCreditLineAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCreditLineAssignmentStatus status) {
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

    public boolean canMoveTo(WeightedCreditLineAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedCreditLineAssignmentStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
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

    public void moveTo(WeightedCreditLineAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted credit line assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "weighted credit line assignment", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedTotal() {
        return Math.round((rate + (double) sequence) * 100.0) / 100.0;
    }

    public WeightedCreditLineAssignment copy() {
        return new WeightedCreditLineAssignment(
                code,
                title,
                region,
                exposure,
                pinned,
                segment,
                summary,
                tags,
                timezone,
                rate,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
