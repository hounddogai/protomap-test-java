package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.text.Text;

/** A fallback submission override as the submission team keeps it. */
public final class FallbackSubmissionOverride {
    private final String code;
    private String name;
    private String reviewer;
    private String description;
    private final String channel;
    private final String title;
    private final double margin;
    private final String timezone;
    private FallbackSubmissionOverrideStatus status;

    public FallbackSubmissionOverride(
            String code,
            String name,
            String reviewer,
            String description,
            String channel,
            String title,
            double margin,
            String timezone,
            FallbackSubmissionOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.description = description;
        this.channel = channel;
        this.title = title;
        this.margin = margin;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getChannel() {
        return channel;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public String getTimezone() {
        return timezone;
    }

    public FallbackSubmissionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackSubmissionOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackSubmissionOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FallbackSubmissionOverrideStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackSubmissionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback submission override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return margin;
    }

    public FallbackSubmissionOverride copy() {
        return new FallbackSubmissionOverride(
                code,
                name,
                reviewer,
                description,
                channel,
                title,
                margin,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
