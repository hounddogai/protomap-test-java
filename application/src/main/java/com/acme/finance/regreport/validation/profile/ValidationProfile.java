package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One validation profile, with what the planners need to act on it. */
public final class ValidationProfile {
    private final String code;
    private final String name;
    private String source;
    private final List<String> tags;
    private double amount;
    private double ratio;
    private String channel;
    private final int durationMinutes;
    private ValidationProfileStatus status;

    public ValidationProfile(
            String code,
            String name,
            String source,
            List<String> tags,
            double amount,
            double ratio,
            String channel,
            int durationMinutes,
            ValidationProfileStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.tags = tags;
        this.amount = amount;
        this.ratio = ratio;
        this.channel = channel;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public ValidationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationProfileStatus status) {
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

    public boolean canMoveTo(ValidationProfileStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ValidationProfileStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == ValidationProfileStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == ValidationProfileStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == ValidationProfileStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ValidationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "validation profile", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedExposure() {
        return Math.round(amount * ratio * 100.0) / 100.0;
    }

    public ValidationProfile copy() {
        return new ValidationProfile(code, name, source, tags, amount, ratio, channel, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
