package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.text.Text;

/** A legacy nav proposal. Its code is unique within a tenant. */
public final class LegacyNavProposal {
    private String code;
    private String label;
    private double rate;
    private final String region;
    private String channel;
    private final String title;
    private int revision;
    private int quantity;
    private int updatedAt;
    private LegacyNavProposalStatus status;

    public LegacyNavProposal(
            String code,
            String label,
            double rate,
            String region,
            String channel,
            String title,
            int revision,
            int quantity,
            int updatedAt,
            LegacyNavProposalStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.region = region;
        this.channel = channel;
        this.title = title;
        this.revision = revision;
        this.quantity = quantity;
        this.updatedAt = updatedAt;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getRegion() {
        return region;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LegacyNavProposalStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyNavProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyNavProposalStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LegacyNavProposalStatus.DONE || next == LegacyNavProposalStatus.FAILED;
            }
            case DONE -> {
                return next == LegacyNavProposalStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LegacyNavProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy nav proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round(((double) quantity - (double) revision) * 100.0) / 100.0;
    }

    public LegacyNavProposal copy() {
        return new LegacyNavProposal(code, label, rate, region, channel, title, revision, quantity, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
