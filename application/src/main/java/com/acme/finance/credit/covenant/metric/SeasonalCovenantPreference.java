package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A seasonal covenant preference as the covenant team keeps it. */
public final class SeasonalCovenantPreference {
    private final String code;
    private final String title;
    private final int tenorDays;
    private final boolean active;
    private final String contactEmail;
    private final Map<String, String> attributes;
    private final String channel;
    private final boolean visible;
    private final int limit;
    private final String region;
    private final String timezone;
    private SeasonalCovenantPreferenceStatus status;

    public SeasonalCovenantPreference(
            String code,
            String title,
            int tenorDays,
            boolean active,
            String contactEmail,
            Map<String, String> attributes,
            String channel,
            boolean visible,
            int limit,
            String region,
            String timezone,
            SeasonalCovenantPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.active = active;
        this.contactEmail = contactEmail;
        this.attributes = attributes;
        this.channel = channel;
        this.visible = visible;
        this.limit = limit;
        this.region = region;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isActive() {
        return active;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getLimit() {
        return limit;
    }

    public String getRegion() {
        return region;
    }

    public String getTimezone() {
        return timezone;
    }

    public SeasonalCovenantPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCovenantPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalCovenantPreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SeasonalCovenantPreferenceStatus.ACTIVE || next == SeasonalCovenantPreferenceStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == SeasonalCovenantPreferenceStatus.ACTIVE || next == SeasonalCovenantPreferenceStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == SeasonalCovenantPreferenceStatus.SUSPENDED || next == SeasonalCovenantPreferenceStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalCovenantPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal covenant preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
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

    public double adjustedVolume() {
        return Math.round(((double) limit - (double) tenorDays) * 100.0) / 100.0;
    }

    public SeasonalCovenantPreference copy() {
        return new SeasonalCovenantPreference(
                code,
                title,
                tenorDays,
                active,
                contactEmail,
                attributes,
                channel,
                visible,
                limit,
                region,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
