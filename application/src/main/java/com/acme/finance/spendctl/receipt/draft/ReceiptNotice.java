package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.text.Text;

/** A receipt notice as the receipt team keeps it. */
public final class ReceiptNotice {
    private final String code;
    private final String name;
    private final String counterparty;
    private double ratio;
    private String locale;
    private final String contactEmail;
    private final String channel;
    private final int priority;
    private int graceDays;
    private final int valueDate;
    private final double discount;
    private ReceiptNoticeStatus status;

    public ReceiptNotice(
            String code,
            String name,
            String counterparty,
            double ratio,
            String locale,
            String contactEmail,
            String channel,
            int priority,
            int graceDays,
            int valueDate,
            double discount,
            ReceiptNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.ratio = ratio;
        this.locale = locale;
        this.contactEmail = contactEmail;
        this.channel = channel;
        this.priority = priority;
        this.graceDays = graceDays;
        this.valueDate = valueDate;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getChannel() {
        return channel;
    }

    public int getPriority() {
        return priority;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getDiscount() {
        return discount;
    }

    public ReceiptNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptNoticeStatus status) {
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

    public boolean canMoveTo(ReceiptNoticeStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ReceiptNoticeStatus.DRAINING || next == ReceiptNoticeStatus.STOPPED;
            }
            case WARMING -> {
                return next == ReceiptNoticeStatus.READY || next == ReceiptNoticeStatus.STOPPED;
            }
            case READY -> {
                return next == ReceiptNoticeStatus.DRAINING || next == ReceiptNoticeStatus.STOPPED;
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

    public void moveTo(ReceiptNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedValue() {
        return Math.round((ratio + discount) * 100.0) / 100.0;
    }

    public ReceiptNotice copy() {
        return new ReceiptNotice(
                code,
                name,
                counterparty,
                ratio,
                locale,
                contactEmail,
                channel,
                priority,
                graceDays,
                valueDate,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
