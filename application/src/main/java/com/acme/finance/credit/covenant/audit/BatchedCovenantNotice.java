package com.acme.finance.credit.covenant.audit;

import com.acme.finance.kit.text.Text;

/** One batched covenant notice, with what the planners need to act on it. */
public final class BatchedCovenantNotice {
    private final String code;
    private final String name;
    private String phone;
    private String timezone;
    private double discount;
    private final double rate;
    private final String segment;
    private int quantity;
    private final double approvalLimit;
    private final String locale;
    private final boolean approved;
    private BatchedCovenantNoticeStatus status;

    public BatchedCovenantNotice(
            String code,
            String name,
            String phone,
            String timezone,
            double discount,
            double rate,
            String segment,
            int quantity,
            double approvalLimit,
            String locale,
            boolean approved,
            BatchedCovenantNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.timezone = timezone;
        this.discount = discount;
        this.rate = rate;
        this.segment = segment;
        this.quantity = quantity;
        this.approvalLimit = approvalLimit;
        this.locale = locale;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getRate() {
        return rate;
    }

    public String getSegment() {
        return segment;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getLocale() {
        return locale;
    }

    public boolean isApproved() {
        return approved;
    }

    public BatchedCovenantNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCovenantNoticeStatus status) {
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

    public boolean canMoveTo(BatchedCovenantNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == BatchedCovenantNoticeStatus.REJECTED || next == BatchedCovenantNoticeStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == BatchedCovenantNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(BatchedCovenantNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched covenant notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedVolume() {
        return Math.round((double) quantity * rate * 100.0) / 100.0;
    }

    public BatchedCovenantNotice copy() {
        return new BatchedCovenantNotice(
                code,
                name,
                phone,
                timezone,
                discount,
                rate,
                segment,
                quantity,
                approvalLimit,
                locale,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
