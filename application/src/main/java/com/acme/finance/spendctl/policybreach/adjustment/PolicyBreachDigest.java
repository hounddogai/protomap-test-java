package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.text.Text;

/** A policy breach digest. Its code is unique within a tenant. */
public final class PolicyBreachDigest {
    private final String code;
    private String title;
    private final double ratio;
    private int startsAt;
    private final boolean archived;
    private int version;
    private final double margin;
    private final String unit;
    private String locale;
    private final int endsAt;
    private final int valueDate;
    private PolicyBreachDigestStatus status;

    public PolicyBreachDigest(
            String code,
            String title,
            double ratio,
            int startsAt,
            boolean archived,
            int version,
            double margin,
            String unit,
            String locale,
            int endsAt,
            int valueDate,
            PolicyBreachDigestStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.startsAt = startsAt;
        this.archived = archived;
        this.version = version;
        this.margin = margin;
        this.unit = unit;
        this.locale = locale;
        this.endsAt = endsAt;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getRatio() {
        return ratio;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getMargin() {
        return margin;
    }

    public String getUnit() {
        return unit;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public PolicyBreachDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachDigestStatus status) {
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

    public boolean canMoveTo(PolicyBreachDigestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PolicyBreachDigestStatus.PUBLISHED || next == PolicyBreachDigestStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PolicyBreachDigestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedTotal() {
        return Math.round((ratio + (double) endsAt) * 100.0) / 100.0;
    }

    public PolicyBreachDigest copy() {
        return new PolicyBreachDigest(
                code,
                title,
                ratio,
                startsAt,
                archived,
                version,
                margin,
                unit,
                locale,
                endsAt,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
