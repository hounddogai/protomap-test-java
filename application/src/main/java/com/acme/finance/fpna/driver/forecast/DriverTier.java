package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A driver tier. Its code is unique within a tenant. */
public final class DriverTier {
    private String code;
    private String title;
    private int startsAt;
    private final double amount;
    private final Map<String, String> attributes;
    private String country;
    private String currency;
    private int createdAt;
    private final String locale;
    private final boolean pinned;
    private DriverTierStatus status;

    public DriverTier(
            String code,
            String title,
            int startsAt,
            double amount,
            Map<String, String> attributes,
            String country,
            String currency,
            int createdAt,
            String locale,
            boolean pinned,
            DriverTierStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.amount = amount;
        this.attributes = attributes;
        this.country = country;
        this.currency = currency;
        this.createdAt = createdAt;
        this.locale = locale;
        this.pinned = pinned;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getAmount() {
        return amount;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getLocale() {
        return locale;
    }

    public boolean isPinned() {
        return pinned;
    }

    public DriverTierStatus getStatus() {
        return status;
    }

    public void setStatus(DriverTierStatus status) {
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

    public boolean canMoveTo(DriverTierStatus next) {
        switch (status) {
            case NEW -> {
                return next == DriverTierStatus.FAILED;
            }
            case QUEUED -> {
                return next == DriverTierStatus.RUNNING || next == DriverTierStatus.DONE;
            }
            case RUNNING -> {
                return next == DriverTierStatus.DONE || next == DriverTierStatus.FAILED;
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

    public void moveTo(DriverTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double adjustedLoad() {
        return Math.round(((double) createdAt - amount) * 100.0) / 100.0;
    }

    public DriverTier copy() {
        return new DriverTier(
                code,
                title,
                startsAt,
                amount,
                attributes,
                country,
                currency,
                createdAt,
                locale,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
