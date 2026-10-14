package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One adaptive policy breach window, with what the planners need to act on it. */
public final class AdaptivePolicyBreachWindow {
    private String code;
    private final String title;
    private int expiresAt;
    private final Map<String, String> attributes;
    private final int createdAt;
    private final int endsAt;
    private final String segment;
    private String channel;
    private final double principal;
    private final double budget;
    private AdaptivePolicyBreachWindowStatus status;

    public AdaptivePolicyBreachWindow(
            String code,
            String title,
            int expiresAt,
            Map<String, String> attributes,
            int createdAt,
            int endsAt,
            String segment,
            String channel,
            double principal,
            double budget,
            AdaptivePolicyBreachWindowStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.attributes = attributes;
        this.createdAt = createdAt;
        this.endsAt = endsAt;
        this.segment = segment;
        this.channel = channel;
        this.principal = principal;
        this.budget = budget;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public String getSegment() {
        return segment;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getBudget() {
        return budget;
    }

    public AdaptivePolicyBreachWindowStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptivePolicyBreachWindowStatus status) {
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

    public boolean canMoveTo(AdaptivePolicyBreachWindowStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == AdaptivePolicyBreachWindowStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == AdaptivePolicyBreachWindowStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == AdaptivePolicyBreachWindowStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AdaptivePolicyBreachWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive policy breach window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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
        return Math.round(((double) endsAt + (double) expiresAt) * 100.0) / 100.0;
    }

    public AdaptivePolicyBreachWindow copy() {
        return new AdaptivePolicyBreachWindow(
                code,
                title,
                expiresAt,
                attributes,
                createdAt,
                endsAt,
                segment,
                channel,
                principal,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
