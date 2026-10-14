package com.acme.finance.credit.collateral.forecast;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a collateral exception and its current status. */
public final class CollateralException {
    private String code;
    private String title;
    private final String summary;
    private int graceDays;
    private int revision;
    private final boolean active;
    private final double score;
    private final Map<String, String> attributes;
    private String locale;
    private final double interestRate;
    private CollateralExceptionStatus status;

    public CollateralException(
            String code,
            String title,
            String summary,
            int graceDays,
            int revision,
            boolean active,
            double score,
            Map<String, String> attributes,
            String locale,
            double interestRate,
            CollateralExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.graceDays = graceDays;
        this.revision = revision;
        this.active = active;
        this.score = score;
        this.attributes = attributes;
        this.locale = locale;
        this.interestRate = interestRate;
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

    public String getSummary() {
        return summary;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isActive() {
        return active;
    }

    public double getScore() {
        return score;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public CollateralExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralExceptionStatus status) {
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

    public boolean canMoveTo(CollateralExceptionStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CollateralExceptionStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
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

    public void moveTo(CollateralExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "collateral exception", code);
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

    public double netValue() {
        return Math.round(((double) revision - (double) graceDays) * 100.0) / 100.0;
    }

    public CollateralException copy() {
        return new CollateralException(
                code,
                title,
                summary,
                graceDays,
                revision,
                active,
                score,
                attributes,
                locale,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
