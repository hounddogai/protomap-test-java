package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.text.Text;

/** A filing notice. Its code is unique within a tenant. */
public final class FilingNotice {
    private final String code;
    private final String name;
    private String label;
    private int windowDays;
    private String region;
    private final int retries;
    private final String phone;
    private final String costCenter;
    private double cost;
    private final double exposure;
    private FilingNoticeStatus status;

    public FilingNotice(
            String code,
            String name,
            String label,
            int windowDays,
            String region,
            int retries,
            String phone,
            String costCenter,
            double cost,
            double exposure,
            FilingNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.windowDays = windowDays;
        this.region = region;
        this.retries = retries;
        this.phone = phone;
        this.costCenter = costCenter;
        this.cost = cost;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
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

    public void setRegion(String region) {
        this.region = region;
    }

    public int getRetries() {
        return retries;
    }

    public String getPhone() {
        return phone;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getExposure() {
        return exposure;
    }

    public FilingNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(FilingNoticeStatus status) {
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

    public boolean canMoveTo(FilingNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FilingNoticeStatus.APPROVED || next == FilingNoticeStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FilingNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FilingNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round((double) windowDays * exposure * 100.0) / 100.0;
    }

    public FilingNotice copy() {
        return new FilingNotice(
                code,
                name,
                label,
                windowDays,
                region,
                retries,
                phone,
                costCenter,
                cost,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
