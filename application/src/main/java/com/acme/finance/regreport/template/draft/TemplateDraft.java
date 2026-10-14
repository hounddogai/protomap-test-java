package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.text.Text;

/** A template draft. Its code is unique within a tenant. */
public final class TemplateDraft {
    private String code;
    private String title;
    private double discount;
    private String channel;
    private final String fiscalPeriod;
    private final int batchSize;
    private final String notes;
    private final String timezone;
    private TemplateDraftStatus status;

    public TemplateDraft(
            String code,
            String title,
            double discount,
            String channel,
            String fiscalPeriod,
            int batchSize,
            String notes,
            String timezone,
            TemplateDraftStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.channel = channel;
        this.fiscalPeriod = fiscalPeriod;
        this.batchSize = batchSize;
        this.notes = notes;
        this.timezone = timezone;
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

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getNotes() {
        return notes;
    }

    public String getTimezone() {
        return timezone;
    }

    public TemplateDraftStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateDraftStatus status) {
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

    public boolean canMoveTo(TemplateDraftStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == TemplateDraftStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "template draft", code);
    }

    public double adjustedTotal() {
        return Math.round(discount * (double) batchSize * 100.0) / 100.0;
    }

    public TemplateDraft copy() {
        return new TemplateDraft(code, title, discount, channel, fiscalPeriod, batchSize, notes, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
