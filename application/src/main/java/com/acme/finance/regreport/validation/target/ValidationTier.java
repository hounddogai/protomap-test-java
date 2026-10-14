package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a validation tier and its current status. */
public final class ValidationTier {
    private final String code;
    private final String name;
    private final int windowDays;
    private final String title;
    private final double ceiling;
    private int startsAt;
    private final String locale;
    private final List<String> tags;
    private final int retries;
    private ValidationTierStatus status;

    public ValidationTier(
            String code,
            String name,
            int windowDays,
            String title,
            double ceiling,
            int startsAt,
            String locale,
            List<String> tags,
            int retries,
            ValidationTierStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.title = title;
        this.ceiling = ceiling;
        this.startsAt = startsAt;
        this.locale = locale;
        this.tags = tags;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getTitle() {
        return title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getLocale() {
        return locale;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getRetries() {
        return retries;
    }

    public ValidationTierStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ValidationTierStatus.APPROVED || next == ValidationTierStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedTotal() {
        return Math.round(((double) startsAt - (double) retries) * 100.0) / 100.0;
    }

    public ValidationTier copy() {
        return new ValidationTier(code, name, windowDays, title, ceiling, startsAt, locale, tags, retries, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
