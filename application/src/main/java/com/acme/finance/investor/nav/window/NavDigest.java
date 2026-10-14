package com.acme.finance.investor.nav.window;

import com.acme.finance.kit.text.Text;

/** A nav digest. Its code is unique within a tenant. */
public final class NavDigest {
    private final String code;
    private final String title;
    private final double weight;
    private String costCenter;
    private final double ratio;
    private String checksum;
    private NavDigestStatus status;

    public NavDigest(
            String code,
            String title,
            double weight,
            String costCenter,
            double ratio,
            String checksum,
            NavDigestStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.costCenter = costCenter;
        this.ratio = ratio;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getWeight() {
        return weight;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getRatio() {
        return ratio;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public NavDigestStatus getStatus() {
        return status;
    }

    public void setStatus(NavDigestStatus status) {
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

    public boolean canMoveTo(NavDigestStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == NavDigestStatus.REOPENED || next == NavDigestStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == NavDigestStatus.REOPENED || next == NavDigestStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NavDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netExposure() {
        return Math.round((weight - ratio) * 100.0) / 100.0;
    }

    public NavDigest copy() {
        return new NavDigest(code, title, weight, costCenter, ratio, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
