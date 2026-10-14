package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a exposure exception and its current status. */
public final class ExposureException {
    private String code;
    private String title;
    private double ratio;
    private String channel;
    private final Map<String, String> attributes;
    private ExposureExceptionStatus status;

    public ExposureException(
            String code,
            String title,
            double ratio,
            String channel,
            Map<String, String> attributes,
            ExposureExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.channel = channel;
        this.attributes = attributes;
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

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public ExposureExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureExceptionStatus status) {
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

    public boolean canMoveTo(ExposureExceptionStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ExposureExceptionStatus.REVOKED || next == ExposureExceptionStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ExposureExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "exposure exception", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return ratio;
    }

    public ExposureException copy() {
        return new ExposureException(code, title, ratio, channel, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
