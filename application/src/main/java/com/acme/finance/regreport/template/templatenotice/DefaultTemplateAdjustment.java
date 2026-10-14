package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.text.Text;

/** One default template adjustment, with what the planners need to act on it. */
public final class DefaultTemplateAdjustment {
    private String code;
    private String name;
    private String contactEmail;
    private final String costCenter;
    private final String country;
    private int startsAt;
    private final String locale;
    private int windowDays;
    private final String region;
    private final int graceDays;
    private DefaultTemplateAdjustmentStatus status;

    public DefaultTemplateAdjustment(
            String code,
            String name,
            String contactEmail,
            String costCenter,
            String country,
            int startsAt,
            String locale,
            int windowDays,
            String region,
            int graceDays,
            DefaultTemplateAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.costCenter = costCenter;
        this.country = country;
        this.startsAt = startsAt;
        this.locale = locale;
        this.windowDays = windowDays;
        this.region = region;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCountry() {
        return country;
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

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getRegion() {
        return region;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public DefaultTemplateAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultTemplateAdjustmentStatus status) {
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

    public boolean canMoveTo(DefaultTemplateAdjustmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == DefaultTemplateAdjustmentStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == DefaultTemplateAdjustmentStatus.SUSPENDED;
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

    public void moveTo(DefaultTemplateAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default template adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "default template adjustment", code);
    }

    public double projectedVolume() {
        return Math.round(((double) windowDays + (double) startsAt) * 100.0) / 100.0;
    }

    public DefaultTemplateAdjustment copy() {
        return new DefaultTemplateAdjustment(
                code,
                name,
                contactEmail,
                costCenter,
                country,
                startsAt,
                locale,
                windowDays,
                region,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
