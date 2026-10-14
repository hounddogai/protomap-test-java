package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.text.Text;

/** One collateral score, with what the planners need to act on it. */
public final class CollateralScore {
    private String code;
    private String name;
    private final int valueDate;
    private final String phone;
    private String label;
    private final String channel;
    private final String category;
    private final double floorValue;
    private int endsAt;
    private final String segment;
    private CollateralScoreStatus status;

    public CollateralScore(
            String code,
            String name,
            int valueDate,
            String phone,
            String label,
            String channel,
            String category,
            double floorValue,
            int endsAt,
            String segment,
            CollateralScoreStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.phone = phone;
        this.label = label;
        this.channel = channel;
        this.category = category;
        this.floorValue = floorValue;
        this.endsAt = endsAt;
        this.segment = segment;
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

    public int getValueDate() {
        return valueDate;
    }

    public String getPhone() {
        return phone;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getChannel() {
        return channel;
    }

    public String getCategory() {
        return category;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getSegment() {
        return segment;
    }

    public CollateralScoreStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralScoreStatus status) {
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

    public boolean canMoveTo(CollateralScoreStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CollateralScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedLoad() {
        return Math.round((double) valueDate * floorValue * 100.0) / 100.0;
    }

    public CollateralScore copy() {
        return new CollateralScore(
                code,
                name,
                valueDate,
                phone,
                label,
                channel,
                category,
                floorValue,
                endsAt,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
