package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.text.Text;

/** A receipt record. Its code is unique within a tenant. */
public final class ReceiptRecord {
    private String code;
    private final String label;
    private String phone;
    private String channel;
    private final double taxRate;
    private final String source;
    private final int quantity;
    private final double principal;
    private final String invoiceRef;
    private final String locale;
    private ReceiptRecordStatus status;

    public ReceiptRecord(
            String code,
            String label,
            String phone,
            String channel,
            double taxRate,
            String source,
            int quantity,
            double principal,
            String invoiceRef,
            String locale,
            ReceiptRecordStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.channel = channel;
        this.taxRate = taxRate;
        this.source = source;
        this.quantity = quantity;
        this.principal = principal;
        this.invoiceRef = invoiceRef;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSource() {
        return source;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getLocale() {
        return locale;
    }

    public ReceiptRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptRecordStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ReceiptRecordStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == ReceiptRecordStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedLoad() {
        return Math.round(principal * taxRate * 100.0) / 100.0;
    }

    public ReceiptRecord copy() {
        return new ReceiptRecord(
                code,
                label,
                phone,
                channel,
                taxRate,
                source,
                quantity,
                principal,
                invoiceRef,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
