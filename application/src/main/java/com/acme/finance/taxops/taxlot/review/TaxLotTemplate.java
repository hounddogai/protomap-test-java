package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.kit.text.Text;

/** A tax lot template as the tax lot team keeps it. */
public final class TaxLotTemplate {
    private String code;
    private String name;
    private final String channel;
    private final boolean pinned;
    private final String source;
    private final int windowDays;
    private final double margin;
    private final String glAccount;
    private TaxLotTemplateStatus status;

    public TaxLotTemplate(
            String code,
            String name,
            String channel,
            boolean pinned,
            String source,
            int windowDays,
            double margin,
            String glAccount,
            TaxLotTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.pinned = pinned;
        this.source = source;
        this.windowDays = windowDays;
        this.margin = margin;
        this.glAccount = glAccount;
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

    public String getChannel() {
        return channel;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSource() {
        return source;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getMargin() {
        return margin;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public TaxLotTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotTemplateStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == TaxLotTemplateStatus.SUSPENDED || next == TaxLotTemplateStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedLoad() {
        return Math.round((double) windowDays * margin * 100.0) / 100.0;
    }

    public TaxLotTemplate copy() {
        return new TaxLotTemplate(code, name, channel, pinned, source, windowDays, margin, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
