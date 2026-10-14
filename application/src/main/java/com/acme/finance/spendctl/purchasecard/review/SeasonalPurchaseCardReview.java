package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A seasonal purchase card review as the purchase card team keeps it. */
public final class SeasonalPurchaseCardReview {
    private final String code;
    private final String title;
    private final int quantity;
    private final Map<String, String> attributes;
    private final double amount;
    private String locale;
    private final double ceiling;
    private int updatedAt;
    private final String country;
    private final double exposure;
    private SeasonalPurchaseCardReviewStatus status;

    public SeasonalPurchaseCardReview(
            String code,
            String title,
            int quantity,
            Map<String, String> attributes,
            double amount,
            String locale,
            double ceiling,
            int updatedAt,
            String country,
            double exposure,
            SeasonalPurchaseCardReviewStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.attributes = attributes;
        this.amount = amount;
        this.locale = locale;
        this.ceiling = ceiling;
        this.updatedAt = updatedAt;
        this.country = country;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getAmount() {
        return amount;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCountry() {
        return country;
    }

    public double getExposure() {
        return exposure;
    }

    public SeasonalPurchaseCardReviewStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPurchaseCardReviewStatus status) {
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

    public boolean canMoveTo(SeasonalPurchaseCardReviewStatus next) {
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
                return next == SeasonalPurchaseCardReviewStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalPurchaseCardReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal purchase card review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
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

    public double adjustedExposure() {
        return Math.round(((double) quantity - exposure) * 100.0) / 100.0;
    }

    public SeasonalPurchaseCardReview copy() {
        return new SeasonalPurchaseCardReview(
                code,
                title,
                quantity,
                attributes,
                amount,
                locale,
                ceiling,
                updatedAt,
                country,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
