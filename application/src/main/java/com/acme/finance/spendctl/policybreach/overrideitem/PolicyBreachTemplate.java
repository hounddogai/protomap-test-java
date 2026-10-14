package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One policy breach template, with what the planners need to act on it. */
public final class PolicyBreachTemplate {
    private String code;
    private String label;
    private final int priority;
    private int revision;
    private final String externalRef;
    private final double interestRate;
    private final List<String> tags;
    private int createdAt;
    private final double rate;
    private String timezone;
    private final String checksum;
    private PolicyBreachTemplateStatus status;

    public PolicyBreachTemplate(
            String code,
            String label,
            int priority,
            int revision,
            String externalRef,
            double interestRate,
            List<String> tags,
            int createdAt,
            double rate,
            String timezone,
            String checksum,
            PolicyBreachTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.revision = revision;
        this.externalRef = externalRef;
        this.interestRate = interestRate;
        this.tags = tags;
        this.createdAt = createdAt;
        this.rate = rate;
        this.timezone = timezone;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getPriority() {
        return priority;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getRate() {
        return rate;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getChecksum() {
        return checksum;
    }

    public PolicyBreachTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachTemplateStatus status) {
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

    public boolean canMoveTo(PolicyBreachTemplateStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PolicyBreachTemplateStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PolicyBreachTemplateStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedLoad() {
        return Math.round((double) createdAt * interestRate * 100.0) / 100.0;
    }

    public PolicyBreachTemplate copy() {
        return new PolicyBreachTemplate(
                code,
                label,
                priority,
                revision,
                externalRef,
                interestRate,
                tags,
                createdAt,
                rate,
                timezone,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
