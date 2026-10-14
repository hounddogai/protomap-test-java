package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A rolling template policy as the template team keeps it. */
public final class RollingTemplatePolicy {
    private final String code;
    private final String label;
    private final String channel;
    private int revision;
    private final double minimum;
    private final List<String> tags;
    private final int priority;
    private final int windowDays;
    private final String country;
    private RollingTemplatePolicyStatus status;

    public RollingTemplatePolicy(
            String code,
            String label,
            String channel,
            int revision,
            double minimum,
            List<String> tags,
            int priority,
            int windowDays,
            String country,
            RollingTemplatePolicyStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.revision = revision;
        this.minimum = minimum;
        this.tags = tags;
        this.priority = priority;
        this.windowDays = windowDays;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMinimum() {
        return minimum;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getPriority() {
        return priority;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCountry() {
        return country;
    }

    public RollingTemplatePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(RollingTemplatePolicyStatus status) {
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

    public boolean canMoveTo(RollingTemplatePolicyStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RollingTemplatePolicyStatus.GRANTED || next == RollingTemplatePolicyStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == RollingTemplatePolicyStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == RollingTemplatePolicyStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingTemplatePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling template policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "rolling template policy", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedLoad() {
        return Math.round(((double) revision + (double) priority) * 100.0) / 100.0;
    }

    public RollingTemplatePolicy copy() {
        return new RollingTemplatePolicy(
                code,
                label,
                channel,
                revision,
                minimum,
                tags,
                priority,
                windowDays,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
