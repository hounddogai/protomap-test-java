package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a adaptive template tier and its current status. */
public final class AdaptiveTemplateTier {
    private final String code;
    private final String title;
    private int expiresAt;
    private final String summary;
    private String counterparty;
    private final int limit;
    private final Map<String, String> attributes;
    private int quantity;
    private final int tenorDays;
    private AdaptiveTemplateTierStatus status;

    public AdaptiveTemplateTier(
            String code,
            String title,
            int expiresAt,
            String summary,
            String counterparty,
            int limit,
            Map<String, String> attributes,
            int quantity,
            int tenorDays,
            AdaptiveTemplateTierStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.summary = summary;
        this.counterparty = counterparty;
        this.limit = limit;
        this.attributes = attributes;
        this.quantity = quantity;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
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

    public String getSummary() {
        return summary;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getLimit() {
        return limit;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public AdaptiveTemplateTierStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveTemplateTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveTemplateTierStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AdaptiveTemplateTierStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == AdaptiveTemplateTierStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveTemplateTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive template tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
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
        return Math.round(((double) limit + (double) expiresAt) * 100.0) / 100.0;
    }

    public AdaptiveTemplateTier copy() {
        return new AdaptiveTemplateTier(
                code,
                title,
                expiresAt,
                summary,
                counterparty,
                limit,
                attributes,
                quantity,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
