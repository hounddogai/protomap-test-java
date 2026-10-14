package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One weighted validation template, with what the planners need to act on it. */
public final class WeightedValidationTemplate {
    private String code;
    private String title;
    private final boolean pinned;
    private final String channel;
    private int startsAt;
    private String region;
    private final Map<String, String> attributes;
    private final String externalRef;
    private WeightedValidationTemplateStatus status;

    public WeightedValidationTemplate(
            String code,
            String title,
            boolean pinned,
            String channel,
            int startsAt,
            String region,
            Map<String, String> attributes,
            String externalRef,
            WeightedValidationTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.channel = channel;
        this.startsAt = startsAt;
        this.region = region;
        this.attributes = attributes;
        this.externalRef = externalRef;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getChannel() {
        return channel;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public WeightedValidationTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedValidationTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedValidationTemplateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == WeightedValidationTemplateStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == WeightedValidationTemplateStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(WeightedValidationTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted validation template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "weighted validation template", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return (double) startsAt;
    }

    public WeightedValidationTemplate copy() {
        return new WeightedValidationTemplate(
                code,
                title,
                pinned,
                channel,
                startsAt,
                region,
                attributes,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
