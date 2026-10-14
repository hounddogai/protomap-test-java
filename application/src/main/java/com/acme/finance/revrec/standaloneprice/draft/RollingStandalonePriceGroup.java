package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One rolling standalone price group, with what the planners need to act on it. */
public final class RollingStandalonePriceGroup {
    private final String code;
    private final String title;
    private final boolean visible;
    private final int graceDays;
    private final Map<String, String> attributes;
    private String ownerId;
    private int startsAt;
    private final String phone;
    private double ceiling;
    private int valueDate;
    private RollingStandalonePriceGroupStatus status;

    public RollingStandalonePriceGroup(
            String code,
            String title,
            boolean visible,
            int graceDays,
            Map<String, String> attributes,
            String ownerId,
            int startsAt,
            String phone,
            double ceiling,
            int valueDate,
            RollingStandalonePriceGroupStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.graceDays = graceDays;
        this.attributes = attributes;
        this.ownerId = ownerId;
        this.startsAt = startsAt;
        this.phone = phone;
        this.ceiling = ceiling;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getPhone() {
        return phone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public RollingStandalonePriceGroupStatus getStatus() {
        return status;
    }

    public void setStatus(RollingStandalonePriceGroupStatus status) {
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

    public boolean canMoveTo(RollingStandalonePriceGroupStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RollingStandalonePriceGroupStatus.GRANTED || next == RollingStandalonePriceGroupStatus.REVOKED;
            }
            case GRANTED -> {
                return next == RollingStandalonePriceGroupStatus.REVOKED || next == RollingStandalonePriceGroupStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == RollingStandalonePriceGroupStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingStandalonePriceGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling standalone price group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "rolling standalone price group", code);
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

    public double weightedValue() {
        return Math.round((double) startsAt * ceiling * 100.0) / 100.0;
    }

    public RollingStandalonePriceGroup copy() {
        return new RollingStandalonePriceGroup(
                code,
                title,
                visible,
                graceDays,
                attributes,
                ownerId,
                startsAt,
                phone,
                ceiling,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
