package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.text.Text;

/** One capped purchase card metric, with what the planners need to act on it. */
public final class CappedPurchaseCardMetric {
    private String code;
    private String title;
    private final String checksum;
    private String source;
    private final String channel;
    private final String ownerId;
    private final double amount;
    private final int graceDays;
    private final String phone;
    private CappedPurchaseCardMetricStatus status;

    public CappedPurchaseCardMetric(
            String code,
            String title,
            String checksum,
            String source,
            String channel,
            String ownerId,
            double amount,
            int graceDays,
            String phone,
            CappedPurchaseCardMetricStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.source = source;
        this.channel = channel;
        this.ownerId = ownerId;
        this.amount = amount;
        this.graceDays = graceDays;
        this.phone = phone;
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

    public String getChecksum() {
        return checksum;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getChannel() {
        return channel;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getAmount() {
        return amount;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getPhone() {
        return phone;
    }

    public CappedPurchaseCardMetricStatus getStatus() {
        return status;
    }

    public void setStatus(CappedPurchaseCardMetricStatus status) {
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

    public boolean canMoveTo(CappedPurchaseCardMetricStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CappedPurchaseCardMetricStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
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

    public void moveTo(CappedPurchaseCardMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped purchase card metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped purchase card metric", code);
    }

    public double weightedExposure() {
        return Math.round(((double) graceDays + amount) * 100.0) / 100.0;
    }

    public CappedPurchaseCardMetric copy() {
        return new CappedPurchaseCardMetric(
                code,
                title,
                checksum,
                source,
                channel,
                ownerId,
                amount,
                graceDays,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
